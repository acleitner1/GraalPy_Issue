package com.oracle.truffle.scran.language;

import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.Instrumenter;
import com.oracle.truffle.api.nodes.Node;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument;

import java.util.List;

public abstract class LanguageAdapter{

    /* Examine the input frame to get the function name */
    public abstract String getFuncName(VirtualFrame frame, Node instrumentedNode, String primaryFileSimpleName );

    /* Get the node name from attributes  */
    public abstract String getScriptAnalyzerNodeName(Node instrumentedNode);

    /*  get the types of the function arguments for the function being called*/
     public  abstract List <String> getArgumentTypes(VirtualFrame frame);

     /* get a node specific attribute*/
     public abstract Object getAttribute(Node instrumentedNode, String key);


    /* chech if the node is a method function call*/
     public abstract boolean isMethod(Node InstrumentedNode);   
    
     /*Check if the given function name is builtin function */
    //  public abstract boolean isBuiltInRoot(String funcName,  Node instrumentedNode, String primaryFileSimpleName );

     /* */
     public abstract boolean isGenericBuiltin(Node instrumentedNode);

     /* this method help us to determine if we are at the main entry point of the script being run */
     public abstract boolean isMainSymbol(String rootName);

     /*Detect wheter a function is an internal builtin function or not */
    public abstract boolean isBuiltInRoot(String funcName, String getPrimaryFileSimpleName , Node InstrumentedNode);

     public abstract boolean isBuiltInFunction(Node instrumentedNode, String source, String primaryFileSimpleName);
    
   
    /*Allow the adpter to attach his own event filter to the main instrument */
     public abstract void attachEventFactories(Instrumenter instrumenter, ScriptAnalyzerInstrument instrument);
    
    }