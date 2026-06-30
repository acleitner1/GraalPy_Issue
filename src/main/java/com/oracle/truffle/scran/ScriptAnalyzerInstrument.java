
package com.oracle.truffle.scran;


// import com.oracle.truffle.api.instrumentation.TruffleInstrument;

import org.graalvm.options.OptionCategory;
import org.graalvm.options.OptionDescriptors;
import org.graalvm.options.OptionKey;
import org.graalvm.options.OptionStability;
import org.graalvm.options.OptionValues;
import com.oracle.truffle.api.Option;
import com.oracle.truffle.api.instrumentation.Instrumenter;
import java.util.List;
import java.io.IOException; 
import java.util.HashSet; 
import java.util.Set; 


// import com.oracle.truffle.api.instrumentation.ExecutionEventNodeFactory;
// import com.oracle.truffle.api.instrumentation.EventContext;
// import com.oracle.truffle.api.instrumentation.ExecutionEventNode; 
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.ExecutionEventNodeFactory;
import com.oracle.truffle.api.instrumentation.ExecutionEventNode;
import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.instrumentation.SourceSectionFilter;

// import com.oracle.truffle.api.instrumentation.SourceSectionFilter;

import com.oracle.truffle.scran.language.LanguageAdapter;
import com.oracle.truffle.scran.language.LanguageAdapterFactory;
import com.oracle.truffle.api.instrumentation.TruffleInstrument;
import com.oracle.truffle.api.instrumentation.TruffleInstrument.Registration;


import java.util.Map; 
import java.util.HashMap; 
import java.util.Set; 
import java.util.HashSet; 
import java.util.ArrayList; 
import java.io.File;  
import java.io.FileWriter; 

// import com.oracle.truffle.polyt.partitioner.Partitioner;
// import com.oracle.truffle.polyt.partitioner.Partitioner.FunctionType;

import com.oracle.truffle.scran.utils.Logger;

// Graph coloring problem: control flow graphs.

/**
 * pyuhala PolyTaint is a Truffle instrumentation tool for taint analysis and partitioning of
 * polyglot applications for Intel SGX enclaves. Polytaint leverages the use of secureL types to
 * figure out which methods should be included inside the enclave and which to keep out. The final
 * results are then used by the partitioning module of polytaint to build a trusted and untrusted
 * native image Java application which will be compiled to machine code in substratevm.
 * 
 */
@Registration(id = "script-analyzer", name = "Script Analyzer", version = "0.1",
                services = ScriptAnalyzerInstrument.class)
public final class ScriptAnalyzerInstrument extends TruffleInstrument {
   // Options are things that can be done with this class 

        @Option(name = "", help = "Enable Script Analyzer tool (default: true).",
                        category = OptionCategory.USER, stability = OptionStability.STABLE)
        public static final OptionKey<Boolean> ENABLED = new OptionKey<>(true);

        @Option(name = "PrintCoverage",
                        help = "Print coverage to stdout on process exit (default: true).",
                        category = OptionCategory.USER, stability = OptionStability.STABLE) 
                        public static final OptionKey<Boolean> PRINT_COVERAGE = new OptionKey<>(true);

        @Option(name = "script-analyzer-script", help = "Script file path", category = OptionCategory.USER, stability = OptionStability.STABLE)
                        static final OptionKey<String> SCRIPT = new OptionKey<>("");

        @Option(name = "script-analyzer-manifest", help = "Manifest file path", category = OptionCategory.USER, stability = OptionStability.STABLE)
                        static final OptionKey<String> MANIFEST = new OptionKey<>("");

        

        public static final OptionKey<String> OUTPUT_FOLDER = new OptionKey<>("");
        public LanguageAdapter languageAdapter;

        public enum Guest {
                JS, RUBY, PYTHON, UNDEFINED
        };

        public enum BenchType {
                IO, CPU
        };

        public enum SensitivityLevels { 
                HighlyRestricted , Restricted , Sensitive, Public; 
        }

        public static final String ID = "script-analyzer";
         private Env instrumentEnv;
        private Instrumenter instrumenter;
        public static Guest primaryGuest = Guest.UNDEFINED;
        public static String primaryFile;
        public static String guestLanguageId;
        public static String outputFolder = "./";
       

        public ScriptAnalyzerInstrument() {
                super();
        }

        public Env getEnv() {
                return instrumentEnv;
        }

        public Instrumenter getInstrumenter() {
                return instrumenter;
        }


@Override
protected void onCreate(Env env) {
                // Need to figure out when exactly to load/read in the variables, so need to have a funciton for that 
                System.out.println(">>> ScriptAnalyzer LOADED <<<");
                Logger.log("--------------- Script Analysis Instrument created ---------------");
                this.instrumentEnv = env;
                this.instrumenter = env.getInstrumenter();
                final OptionValues options = env.getOptions();

                primaryFile =env.getOptions().get(SCRIPT); 
                
                if (primaryFile.endsWith(".py")){ 

                        guestLanguageId = "python";
                }else if (primaryFile.endsWith(".rb")){
                        guestLanguageId = "ruby";
                }else{
                        guestLanguageId = "js";
                
                } // We can add support for other language it is made easy 

                
                try {
                    Logger.log("Initializing the language adapter :)");
                    this.languageAdapter = LanguageAdapterFactory.getAdapter(guestLanguageId);    
                } catch (IllegalArgumentException e) {
                        System.err.println(" Error initialising the language adapter : " + e.getMessage());
                }

                outputFolder = "./"; 
                System.out.println("guestLanguageId = " + guestLanguageId);
        
                setGuestLanguage(guestLanguageId);
               //  partitioner = new Partitioner(primaryFile, guestLanguageId, outputFolder);

                boolean isEnabled = true;
                // ENABLED.getValue(options);
                String imageKind = ""; 
                // NATIVE_IMG""_KIND.getValue(options);
                // boolean isFull = imageKind.equals("full");
                boolean isFull = false; 

                Logger.log("------------------ Instrumentation Information -----------------");
                Logger.log("ImakeKind: " + imageKind);
                Logger.log("Primary File: " + primaryFile);
                Logger.log("Guest language: " + guestLanguageId);
                Logger.log("################################################################");


                /**
                 * Run dynamic analysis only for programs to be partitioned.
                 */
                env.registerService(this);
                if (isEnabled && !isFull) {
                        enable(env);
                }

        }

        public void setGuestLanguage(String langId) {

                if (langId.equals("js")) {
                        primaryGuest = Guest.JS;
                } else if (guestLanguageId.equals("python")) {
                        primaryGuest = Guest.PYTHON;
                }

        }

        /**
         * 
         */
        @Override
        protected void onFinalize(Env env) {
        }

        @Override
        protected OptionDescriptors getOptionDescriptors() {
                return new ScriptAnalyzerInstrumentOptionDescriptors();
        }

        private void enable(final Env env) {

                /**
                 * pyuhala: We create a filter to monitor events which define taint sources (e.g
                 * secureL polyglot instantiation), or that can propagate tainted values across the
                 * program (e.g function calls, var writes, etc)
                 */
                Logger.log(">>>>>>>>>>>>>>>>>>>> enabling script analyzer instrument event filters");
                System.out.print("enabling script analyzer instrument event filters\n"); 

                if (this.languageAdapter != null){
                        this.languageAdapter.attachEventFactories(instrumenter, this);
                }else{
                        System.err.println("No Language adapter found: Impossible to attach filter bro :(");
                }

             

        }

}
