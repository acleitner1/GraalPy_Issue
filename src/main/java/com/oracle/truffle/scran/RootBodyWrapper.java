

package com.oracle.truffle.scran;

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
import com.oracle.truffle.api.object.DynamicObject;
import com.oracle.truffle.dsl.processor.Log;
import com.oracle.truffle.scran.ScriptAnalysisFunction;
import com.oracle.truffle.scran.FunctionType;
import com.oracle.truffle.scran.utils.Logger;
import com.oracle.truffle.scran.ScriptAnalysisNode; 

import com.oracle.truffle.scran.ScriptAnalyzerInstrument.Guest;
import com.oracle.truffle.api.interop.InteropLibrary;


// python
// import com.oracle.graal.python.nodes.instrumentation.NodeObjectDescriptor;
// import com.oracle.graal.python.runtime.PythonContext;

// js

import java.util.List;

/**
 * Generic instrumentation node for monitoring function calls. All function calls with tainted
 * parameters taint the corresponding methods.
 */

public class RootBodyWrapper extends ScriptAnalysisNode {

    public RootBodyWrapper(ScriptAnalyzerInstrument instrument, EventContext context) {
        super(instrument, context);
    }

    @Override
    public void onEnter(VirtualFrame vFrame) {

        Logger.log("in rootbodywrapper onEnter >>>>>>> ");
    }

    /**
     * This wrapper method permits us to obtain return types for the seen methods.
     */
    @Override
    public void onReturnValue(VirtualFrame vFrame, Object result) {
        System.out.println("root body wrapper returning"); 
    }

}