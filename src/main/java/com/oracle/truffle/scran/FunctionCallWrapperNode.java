
package com.oracle.truffle.scran;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import java.util.HashSet; 
// truffle-api
// import com.oracle.graal.python.nodes.PNode;
import com.oracle.truffle.api.CompilerDirectives;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.instrumentation.InstrumentableNode;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.SourceFragmentConsts;
import com.oracle.truffle.scran.SourceFragmentConsts.*;
import com.oracle.truffle.api.nodes.Node;
import com.oracle.truffle.api.source.SourceSection; 
import com.oracle.truffle.api.instrumentation.StandardTags; 
import com.oracle.truffle.api.instrumentation.StandardTags.ReadVariableTag; 
import com.oracle.truffle.api.instrumentation.StandardTags.WriteVariableTag;
import com.oracle.truffle.js.nodes.instrumentation.JSTags;

import com.oracle.truffle.scran.ScriptAnalysisFunction;
import com.oracle.truffle.scran.ScriptAnalysisNode; 
import com.oracle.truffle.scran.FunctionType;
import com.oracle.truffle.scran.utils.Logger;
import com.oracle.truffle.scran.SourceFragmentConsts.SourceInfoID;

import com.oracle.truffle.scran.ScriptAnalyzerInstrument.Guest;
import com.oracle.truffle.api.interop.InteropLibrary;


// python
// import com.oracle.graal.python.nodes.instrumentation.NodeObjectDescriptor;
// import com.oracle.graal.python.runtime.PythonContext;

// js
// import com.oracle.truffle.js.nodes.JavaScriptNode;
// import com.oracle.truffle.js.nodes.function.JSBuiltinNode;
// import com.oracle.truffle.js.nodes.instrumentation.JSTags;

import java.util.ArrayList;
import java.util.List;



/**
 * Generic instrumentation node for monitoring function calls. All function calls with tainted
 * parameters taint the corresponding methods.
 */

public class FunctionCallWrapperNode extends ScriptAnalysisNode {

    public FunctionCallWrapperNode(ScriptAnalyzerInstrument instrument, EventContext context) {
        super(instrument, context);

    }

    // @Override
    public void onEnterxx(VirtualFrame vFrame) {
        /**
         * We don't instrument builtins
         */
        Logger.log("Enter Function Call"); 
    }


    @Override
    public void onReturnValue(VirtualFrame vFrame, Object result) {
        System.out.println("In Function Call Wrapper return");
        return; 
        }

    }
