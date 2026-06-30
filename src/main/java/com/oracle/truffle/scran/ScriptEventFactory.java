

package com.oracle.truffle.scran;


import com.oracle.truffle.api.instrumentation.EventContext;
import com.oracle.truffle.api.instrumentation.ExecutionEventNode;
import com.oracle.truffle.api.instrumentation.ExecutionEventNodeFactory;
import com.oracle.truffle.api.source.SourceSection;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument;
import com.oracle.truffle.scran.ScriptAnalysisNode; 
// import com.oracle.truffle.Scran.nodes.JSEvalWrapperNode;
// import com.oracle.truffle.polyt.nodes.PropertyWriteWrapperNode;
// import com.oracle.truffle.polyt.nodes.FunctionCallWrapperNode;
// import com.oracle.truffle.polyt.nodes.VarWriteWrapperNode;
// import com.oracle.truffle.polyt.nodes.RootWrapperNode;
// import com.oracle.truffle.polyt.nodes.PythonGenericReadWrapper;
// import com.oracle.truffle.polyt.SourceFragmentConsts;
import com.oracle.truffle.scran.EventEnum;
import com.oracle.truffle.scran.ScriptAnalyzerInstrument; 
import com.oracle.truffle.scran.ScriptAnalysisNode; 
// import com.oracle.truffle.polyt.nodes.RootBodyWrapper;

/**
 * A factory for nodes that track secureL statement executions.
 * Factories are used to create "new" nodes to go along with existing nodes 
 * // We're losing the concept of secure nodes, but actually, I think maybe we don't want that 
 * // Oh yeah no we definitely don't want that beacuse we need to be able to propogate the idea of sensitive nodes. oi. 
 * Each time an AST node of interest is created (i.e reaad or write node ), it
 * is instrumented with a node created from this factory.
 */
public final class ScriptEventFactory implements ExecutionEventNodeFactory {

    private ScriptAnalyzerInstrument scriptAnalysis;
    private EventEnum eventId;

    public ScriptEventFactory(ScriptAnalyzerInstrument pt, EventEnum id) {
        this.scriptAnalysis = pt;
        this.eventId = id;

    }

    @Override
    public ExecutionEventNode create(final EventContext context) {

        ScriptAnalysisNode instrumentationNode;

        switch (eventId) {
            case JAVA_ID:
                instrumentationNode = new ScriptAnalysisNode(scriptAnalysis, context);
                break;

            case GENERIC_VAR_WRITE:
                instrumentationNode = new VarWriteWrapperNode(scriptAnalysis, context);
                break;
            case GENERIC_VAR_READ: 
                instrumentationNode = new VarReadWrapperNode(scriptAnalysis, context); 
            break; 
            // case GENERIC_VAR_READ:
            //     instrumentationNode = new PythonGenericReadWrapper(scriptAnalysis, context);
            //     break;
            case FUNC_INVOKE:
                instrumentationNode = new FunctionCallWrapperNode(scriptAnalysis, context);
                break;

            case PROPERTY_WRITE:
                instrumentationNode = new PropertyWriteWrapperNode(scriptAnalysis, context);
                break;

            case ROOT_TAG:
                instrumentationNode = new RootWrapperNode(scriptAnalysis, context);
                break;

            case ROOT_BODY:
                instrumentationNode = new RootBodyWrapper(scriptAnalysis, context);
                break;
            case WRITE_PROPERTY: 
                instrumentationNode = new WritePropertyNode(scriptAnalysis, context); 
                break; 
            case RETURN_CALL: 
                instrumentationNode = new ReturnNode(scriptAnalysis, context); 
                break; 
                
            default:
                instrumentationNode = new ScriptAnalysisNode(scriptAnalysis, context);
                break;
        }
        return instrumentationNode;

    }

}