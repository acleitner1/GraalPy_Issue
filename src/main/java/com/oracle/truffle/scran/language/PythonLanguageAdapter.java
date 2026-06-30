package com.oracle.truffle.scran.language;


import com.oracle.truffle.scran.EventEnum;
import com.oracle.truffle.scran.ScriptAnalysisFunction;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.ScriptEventFactory;
import com.oracle.truffle.scran.SourceFragmentConsts;
import com.oracle.truffle.scran.language.LanguageAdapter;
import com.oracle.truffle.scran.utils.ScriptFilters;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.nodes.Node;
import com.oracle.truffle.api.nodes.RootNode;
import com.oracle.truffle.js.nodes.instrumentation.JSTags;
import com.oracle.truffle.api.instrumentation.StandardTags; 
import com.oracle.truffle.api.instrumentation.StandardTags.WriteVariableTag; 
import com.oracle.truffle.api.instrumentation.StandardTags.ReadVariableTag; 
import com.oracle.truffle.api.instrumentation.StandardTags.StatementTag; 
import com.oracle.truffle.api.instrumentation.StandardTags.ExpressionTag; 

import java.util.ArrayList;
import java.util.List;


import com.oracle.truffle.api.instrumentation.InstrumentableNode;
import com.oracle.truffle.api.instrumentation.Instrumenter;
import com.oracle.truffle.api.instrumentation.StandardTags.CallTag;
import com.oracle.truffle.api.interop.InteropLibrary;
import com.oracle.truffle.api.CompilerDirectives.TruffleBoundary;
import com.oracle.truffle.api.strings.TruffleString;

// js tags
import com.oracle.truffle.js.nodes.JavaScriptNode;
import com.oracle.truffle.js.nodes.function.JSBuiltinNode;
import com.oracle.truffle.js.nodes.instrumentation.JSTags;


//
import com.oracle.truffle.api.instrumentation.SourceSectionFilter;


import com.oracle.truffle.api.instrumentation.SourceSectionFilter;

// public  class JSLanguageAdapter extends LanguageAdapter{
public class PythonLanguageAdapter extends LanguageAdapter{
    



     /**
         * Source section filters used by script Analyzer: 
         */

        protected static final SourceSectionFilter SENSITIVE_STATEMENT_FILTER = SourceSectionFilter
                        .newBuilder().tagIs(StatementTag.class, ExpressionTag.class)
                        .sourceIs((s) -> s.getLanguage().equals(SourceFragmentConsts.SENS_ID))
                        .build();
        
        // Standard write tag class and read tag class 
        protected static final SourceSectionFilter WRITE_VAR_TAG_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(WriteVariableTag.class).build();

        protected static final SourceSectionFilter READ_VAR_TAG_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(ReadVariableTag.class).build();

      //   protected static final SourceSectionFilter JS_EVAL_FILTER =
      //                   SourceSectionFilter.newBuilder().tagIs(JSTags.EvalCallTag.class).build();

      //   protected static final SourceSectionFilter JS_FUNCTION_CALL_FILTER = SourceSectionFilter
      //                   .newBuilder().tagIs(JSTags.FunctionCallTag.class).build();

        protected static final SourceSectionFilter FUNCTION_INVOCATION_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(StandardTags.CallTag.class).build();

        protected static final SourceSectionFilter ROOT_FILTER = SourceSectionFilter
                        .newBuilder().tagIs(StandardTags.RootTag.class).build();

        // protected static final SourceSectionFilter PROPERTY_WRITE_FILTER = SourceSectionFilter
        //                 .newBuilder().tagIs(JSTags.WritePropertyTag.class).build();

        // protected static final SourceSectionFilter WRITE_PROPERTY_FILTER = SourceSectionFilter 
        //                 .newBuilder().tagIs(JSTags.WriteElementTag.class).build();

        // protected static final SourceSectionFilter WRITE_ELEMENT_FILTER = SourceSectionFilter 
        //                 .newBuilder().tagIs(JSTags.WriteElementTag.class).build(); 

      //   protected static final SourceSectionFilter ROOT_BODY_AND_FUNC_CALL = SourceSectionFilter
      //                   .newBuilder()
      //                   .tagIs(StandardTags.RootBodyTag.class, StandardTags.CallTag.class).build();

        protected static final SourceSectionFilter RETURN_FILTER = SourceSectionFilter 
                        .newBuilder().tagIs(StandardTags.StatementTag.class).build(); 
         
                 protected static final SourceSectionFilter ROOT_BODY_FILTER = SourceSectionFilter
                        .newBuilder().tagIs(StandardTags.RootBodyTag.class).build();





    @Override
    public  String getFuncName(VirtualFrame frame, Node instrumentedNode, String primaryFileSimpleName ){

        String name = primaryFileSimpleName + ".";

        Object args [] = frame.getArguments();

        if (args.length > 1){
            Object jsfunc = args[1];
            if (jsfunc instanceof org.graalvm.polyglot.Value value){
                name += value.getMetaObject().toString();
            }
        }

        return name;
    }

    

    @Override
    @TruffleBoundary
    public  Object getAttribute(Node instrumentedNode, String key){
        Object result = null;
        try {
            result = InteropLibrary.getFactory().getUncached()
            .readMember(((InstrumentableNode) instrumentedNode).getNodeObject(), key);
        } catch (Exception e) {
            System.out.println(" the attribute " + key + "don't existe on this node");        
        }

     return result;

    }


    @Override
    public  String getScriptAnalyzerNodeName(Node instrumentedNode){
        String nodeName = null;
        Object nameAttr = getAttribute(instrumentedNode, "name");

        if (nameAttr instanceof TruffleString ts){
            nodeName = ts.toJavaStringUncached();
        }else if (nameAttr instanceof String str){
            nodeName = str;
        }
        return nodeName;
    }


    @Override
    public List <String> getArgumentTypes(VirtualFrame frame){
        List<String> paramTypes  = new ArrayList<>();

        Object[] arguments = frame.getArguments();
        int JS_Offset = 2;

        for (int i = JS_Offset; i<arguments.length; i++){
            paramTypes.add(ScriptAnalysisFunction.getType(arguments[i]));
        }
    
        return paramTypes;
    }

    @Override
    public boolean isMethod(Node instrumentedNode) {
        boolean isFunc = false;
        if (instrumentedNode instanceof JavaScriptNode jsNode) {
            isFunc = jsNode.hasTag(JSTags.FunctionCallTag.class) || jsNode.hasTag(CallTag.class);
        }
        return isFunc;
    }


    @Override 
    public boolean isGenericBuiltin (Node instrumentedNode){
        
        if (instrumentedNode instanceof JavaScriptNode jsNode){
            return jsNode instanceof JSBuiltinNode;
        }
        return false;
    }

    @Override 
    public boolean isMainSymbol(String rootName){
        return rootName != null && rootName.contains(":program");
    }

    @Override
    public boolean isBuiltInRoot(String funcName, String getPrimaryFileSimpleName , Node instrumentedNode){
        boolean isBuiltin = false;

        // first test
        for(String str : SourceFragmentConsts.jsBuiltIns){
            if (funcName != null && funcName.contains(str)){
                isBuiltin = true;
                break;
            }
        }


        //  second test 
        if(!isBuiltin){
            RootNode rootNode = instrumentedNode.getRootNode();
            isBuiltin = rootNode.isInternal();
        }


        return isBuiltin;
    } 

    @Override
    public boolean isBuiltInFunction(Node instrumentedNode, String source, String primaryFileSimpleName){
        boolean isBuiltin = false;
        String desc = instrumentedNode.toString(); 
        // System.out.println("in is built in js: desc: " + desc); 
        // if (desc.contains("JSFunctionCall")){
        //     return true; 
        // }
        // This cannot be JsFunctionCall, as all functions are function calls. This must target the later part of the call string 
        // JSFunctionCallNode$CallNNode@182f1e9a is an internally 
        // defined function 
        // JSFunctionCallNode$Invoke1Node@1133ec6e is a JS func/externaly definied function 

        if (desc.matches("JSFunctionCallNode[$]Call.*Node.*")) { 
            return true; 
        }
        else { 
            System.out.println("not built in: " + desc); 
        }

        for (String str : SourceFragmentConsts.jsBuiltIns) {
            if (source != null && source.contains(str)) {
                isBuiltin = true;
                break;
            }
        }
        
        return isBuiltin;



    }


    @Override
    public void attachEventFactories(Instrumenter instrumenter,ScriptAnalyzerInstrument instrument ){
        System.out.println("Attaching Python-specific event factories...");

        instrumenter.attachExecutionEventFactory(ScriptFilters.WRITE_VAR_TAG_FILTER,
                new ScriptEventFactory(instrument, EventEnum.GENERIC_VAR_WRITE));
       
        instrumenter.attachExecutionEventFactory(ScriptFilters.READ_VAR_TAG_FILTER,
                new ScriptEventFactory(instrument, EventEnum.GENERIC_VAR_READ));
                
        instrumenter.attachExecutionEventFactory(ScriptFilters.ROOT_FILTER,
                new ScriptEventFactory(instrument, EventEnum.ROOT_TAG));
                
        instrumenter.attachExecutionEventFactory(ScriptFilters.FUNCTION_INVOCATION_FILTER,
                new ScriptEventFactory(instrument, EventEnum.FUNC_INVOKE));

          instrumenter.attachExecutionEventFactory(ScriptFilters.ROOT_BODY_FILTER,
                  new ScriptEventFactory(instrument, EventEnum.ROOT_BODY));

      //   instrumenter.attachExecutionEventFactory(JS_EVAL_FILTER,
      //           new ScriptEventFactory(instrument, EventEnum.JS_EVAL));

      //   instrumenter.attachExecutionEventFactory(PROPERTY_WRITE_FILTER,
      //                                   new ScriptEventFactory(instrument, EventEnum.PROPERTY_WRITE));
      //   instrumenter.attachExecutionEventFactory(WRITE_PROPERTY_FILTER, 
      //                                   new ScriptEventFactory(instrument, EventEnum.WRITE_PROPERTY)); 
        
        instrumenter.attachExecutionEventFactory(RETURN_FILTER, 
                                        new ScriptEventFactory(instrument, EventEnum.RETURN_CALL)); 
        // instrumenter.attachExecutionEventFactory(ROOT_BODY_FILTER, 
        //                                 new ScriptEventFactory(instrument, EventEnum.ROOT_BODY)); 
        // instrumenter.attachExecutionEventFactory(JS_EVAL_FILTER, new ScriptEventFactory(instrument, 
        //     EventEnum.FUNC_INVOKE));
        }

}
