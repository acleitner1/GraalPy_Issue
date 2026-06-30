
package com.oracle.truffle.scran;

import com.oracle.truffle.api.instrumentation.LoadSourceSectionEvent;
import com.oracle.truffle.api.instrumentation.LoadSourceSectionListener;
import com.oracle.truffle.api.source.SourceSection;


/**
 * A listener for new {@link SourceSection}s being loaded.
 *
 * Because we
 * {@link PolyTaintInstrument#enable(com.oracle.truffle.api.instrumentation.TruffleInstrument.Env)
 * attached} an instance of this listener, each time a new {@link SourceSection}
 * of interest is
 * loaded, we are notified in the
 * {@link #onLoad(com.oracle.truffle.api.instrumentation.LoadSourceSectionEvent) }
 * method.
 */
final class GatherSourceSectionsListener implements LoadSourceSectionListener {

    private final ScriptAnalyzerInstrument instrument;

    GatherSourceSectionsListener(ScriptAnalyzerInstrument instrument) {
        this.instrument = instrument;
    }

    /**
     * Notification that a new {@link LoadSourceSectionEvent} has occurred.
     *
     * @param event information about the event. We use this information to keep our
     *              {@link PolyTaintInstrument#coverageMap} up to date.
     */
    @Override
    public void onLoad(LoadSourceSectionEvent event) {
        final SourceSection sourceSection = event.getSourceSection();
        
        // instrument.addLoaded(sourceSection);

    }
}