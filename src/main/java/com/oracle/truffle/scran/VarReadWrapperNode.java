package com.oracle.truffle.scran;

// jdk
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

// truffle-api
import com.oracle.truffle.api.CompilerDirectives;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.source.SourceSection;
import com.oracle.truffle.api.nodes.Node; 


// scran
// import com.oracle.truffle.s.SourceFragmentConsts.SourceInfoID;
import com.oracle.truffle.scran.SourceFragmentConsts.SourceInfoID;

import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.ScriptAnalysisFunction;
import com.oracle.truffle.scran.utils.Logger;

/**
 * Generic instrumentation node for variable writes.
 */

public class VarReadWrapperNode extends ScriptAnalysisNode {

    public VarReadWrapperNode(ScriptAnalyzerInstrument instrument, EventContext context) {
        super(instrument, context);

        this.name = getScriptAnalyzerNodeName(ScriptAnalyzerInstrument.guestLanguageId);

    }

    @Override
    public void onInputValue(VirtualFrame frame, EventContext inputContext, int inputIndex,
            Object inputValue) {

         SourceSection inputSource = inputContext.getInstrumentedSourceSection();

        System.out.println(">>>>> on input value event occurred: read>>");
        }

    @Override
    public void onReturnValue(VirtualFrame vFrame, Object result) {
        
        Logger.log(
        "onReturn value for variable write result object-to-string: " + result.toString()); 
    }

}