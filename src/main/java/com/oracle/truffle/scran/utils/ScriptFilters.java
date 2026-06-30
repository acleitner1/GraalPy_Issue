package com.oracle.truffle.scran.utils;

import com.oracle.truffle.api.instrumentation.SourceSectionFilter;
import com.oracle.truffle.api.instrumentation.StandardTags;
import com.oracle.truffle.api.instrumentation.StandardTags.ExpressionTag;
import com.oracle.truffle.api.instrumentation.StandardTags.ReadVariableTag;
import com.oracle.truffle.api.instrumentation.StandardTags.StatementTag;
import com.oracle.truffle.api.instrumentation.StandardTags.WriteVariableTag;
import com.oracle.truffle.js.nodes.instrumentation.JSTags;
import com.oracle.truffle.scran.SourceFragmentConsts;

public class ScriptFilters {
     /**
         * Generic Source section filters used by script Analyzer: 
         */

        public static final SourceSectionFilter SENSITIVE_STATEMENT_FILTER = SourceSectionFilter
                        .newBuilder().tagIs(StatementTag.class, ExpressionTag.class)
                        .sourceIs((s) -> s.getLanguage().equals(SourceFragmentConsts.SENS_ID))
                        .build();
        
        // Standard write tag class and read tag class 
        public static final SourceSectionFilter WRITE_VAR_TAG_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(WriteVariableTag.class).build();

        public static final SourceSectionFilter READ_VAR_TAG_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(ReadVariableTag.class).build();

      

        public static final SourceSectionFilter FUNCTION_INVOCATION_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(StandardTags.CallTag.class).build();

        public static final SourceSectionFilter ROOT_BODY_FILTER = SourceSectionFilter
                        .newBuilder().tagIs(StandardTags.RootBodyTag.class).build();

        public static final SourceSectionFilter ROOT_FILTER =
                        SourceSectionFilter.newBuilder().tagIs(StandardTags.RootTag.class).build();

        public static final SourceSectionFilter ROOT_BODY_AND_FUNC_CALL = SourceSectionFilter
                        .newBuilder()
                        .tagIs(StandardTags.RootBodyTag.class, StandardTags.CallTag.class).build();
}
