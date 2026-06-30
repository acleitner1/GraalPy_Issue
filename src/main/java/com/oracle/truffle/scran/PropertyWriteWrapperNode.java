
package com.oracle.truffle.scran;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Arrays;
import java.util.List;
import java.util.HashSet; 
import com.oracle.truffle.js.nodes.instrumentation.JSTags;


import com.oracle.truffle.api.CompilerDirectives;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.source.SourceSection;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.ScriptAnalysisNode; 
import com.oracle.truffle.api.nodes.Node; 
import com.oracle.truffle.api.instrumentation.InstrumentableNode; 
import com.oracle.truffle.api.instrumentation.StandardTags; 
import com.oracle.truffle.api.instrumentation.StandardTags.WriteVariableTag; 
import com.oracle.truffle.api.instrumentation.StandardTags.ReadVariableTag; 

import com.oracle.truffle.api.strings.TruffleString;

import com.oracle.truffle.scran.utils.Logger;


/**
 * Generic instrumentation node for variable writes.
 */

public class PropertyWriteWrapperNode extends ScriptAnalysisNode {

    protected String property;

    public PropertyWriteWrapperNode(ScriptAnalyzerInstrument instrument, EventContext context) {
        super(instrument, context);

        this.property = "";

    }

    @Override
    public void onInputValue(VirtualFrame frame, EventContext inputContext, int inputIndex, Object inputValue) {
        Logger.log("context number 3: on input value"); 
    }

    @Override
    public void onReturnValue(VirtualFrame vFrame, Object result) {
        // Okay now we're seeing this, time to apply the same rules 
        SourceSection curr_ss = instrumentedNode.getSourceSection(); 
       Logger.log("In property write wrapper: " + curr_ss); 
       return; 
    }

}