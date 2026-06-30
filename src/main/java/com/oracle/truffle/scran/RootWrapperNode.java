

package com.oracle.truffle.scran;

// import com.oracle.graal.python.nodes.PNode;
import com.oracle.truffle.api.CompilerDirectives;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.instrumentation.InstrumentableNode;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.SourceFragmentConsts;
import com.oracle.truffle.scran.SourceFragmentConsts.*;
import com.oracle.truffle.js.nodes.instrumentation.JSTags;
import com.oracle.truffle.api.instrumentation.StandardTags; 
import com.oracle.truffle.api.instrumentation.StandardTags.WriteVariableTag;
import com.oracle.truffle.api.instrumentation.StandardTags.ReadVariableTag;
import com.oracle.truffle.api.source.SourceSection; 



import com.oracle.truffle.api.nodes.Node;

import com.oracle.truffle.scran.ScriptAnalysisFunction;
import com.oracle.truffle.scran.FunctionType;

import com.oracle.truffle.scran.utils.Logger;

import com.oracle.truffle.scran.ScriptAnalyzerInstrument.Guest;

import com.oracle.truffle.api.interop.InteropLibrary;
// import com.oracle.graal.python.nodes.instrumentation.NodeObjectDescriptor;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic instrumentation node for monitoring function calls. All function calls with tainted
 * parameters taint the corresponding methods.
 */

public class RootWrapperNode extends ScriptAnalysisNode {

    public RootWrapperNode(ScriptAnalyzerInstrument instrument, EventContext context) {
        super(instrument, context);
    }

    @Override
    public void onInputValue(VirtualFrame frame, EventContext inputContext, int inputIndex,
            Object inputValue) {

        System.out.println("Root Wrapper Input Value"); 

    }

    @Override
    public void onEnter(VirtualFrame vFrame) {
        System.out.println("on enter root wrapper"); 
        
            return;
    }

    @Override
    public void onReturnValue(VirtualFrame vFrame, Object result) {
        System.out.println("returning root wrapper"); 
    }

}