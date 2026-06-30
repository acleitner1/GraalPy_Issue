
package com.oracle.truffle.scran;

// jdk
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.HashSet; 
import com.oracle.truffle.js.nodes.instrumentation.JSTags;

// truffle-api
import com.oracle.truffle.api.CompilerDirectives;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.source.SourceSection; 
import com.oracle.truffle.api.nodes.Node; 
import com.oracle.truffle.api.instrumentation.InstrumentableNode; 
import com.oracle.truffle.api.instrumentation.StandardTags; 
import com.oracle.truffle.api.instrumentation.StandardTags.WriteVariableTag;
import com.oracle.truffle.api.instrumentation.StandardTags.ReadVariableTag;



// polyt
// import com.oracle.truffle.s.SourceFragmentConsts.SourceInfoID;
import com.oracle.truffle.scran.SourceFragmentConsts.SourceInfoID;

import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.ScriptAnalysisFunction;
// import com.oracle.truffle.polyt.partitioner.Partitioner.FunctionType;
import com.oracle.truffle.scran.utils.Logger;

/**
 * Generic instrumentation node for variable writes.
 */

public class VarWriteWrapperNode extends ScriptAnalysisNode {

    public VarWriteWrapperNode(ScriptAnalyzerInstrument instrument, EventContext context) {
        super(instrument, context);

        this.name = getScriptAnalyzerNodeName(ScriptAnalyzerInstrument.guestLanguageId);

    }

    @Override
    public void onInputValue(VirtualFrame frame, EventContext inputContext, int inputIndex,
            Object inputValue) {
        System.out.println(">>>>> on input value event occurred: write >>");
    }
    
    @Override
    public void onReturnValue(VirtualFrame vFrame, Object result) {
        Logger.log("Return value varwritewrapper"); 
    }
}
