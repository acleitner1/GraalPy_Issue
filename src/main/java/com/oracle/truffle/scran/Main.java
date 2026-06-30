package com.oracle.truffle.scran;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Engine;
import org.graalvm.polyglot.Source;

import java.io.File;

public class Main {

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.out.println("Usage: <script.* language>");
            return;
        }
        System.out.println(args.length); 

        String script = args[0];
        String lang = args[1]; 

        Engine engine = Engine.newBuilder().build();

        System.out.println(engine.getInstruments().keySet());

        engine.getInstruments(); 

        Context context = Context.newBuilder() // without argument mean it will auto detect the right engine (js, python , ruby etc)
            .option("script-analyzer.script-analyzer-script", script)
            .allowAllAccess(true)
            .build();

    ScriptAnalyzerInstrument instrument = context.getEngine()
        .getInstruments()
        .get("script-analyzer")
        .lookup(ScriptAnalyzerInstrument.class);

            context.eval(
                Source.newBuilder(lang, new File(script)).build()
            );
        //}
    }
}