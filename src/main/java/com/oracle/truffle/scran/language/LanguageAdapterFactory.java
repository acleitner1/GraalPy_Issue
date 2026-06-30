package com.oracle.truffle.scran.language;

import com.oracle.truffle.js.runtime.objects.Null;

public class LanguageAdapterFactory {
    /* return the appropriate adapter  for the given guest language */

    public static LanguageAdapter getAdapter(String langId){
        if (langId == null){
            throw new IllegalArgumentException("The language Id can't be null ");
        }
        if (langId.equalsIgnoreCase("js")){
            return new JSLanguageAdapter();
        }
        else if (langId.equalsIgnoreCase("python")) { 
            return new PythonLanguageAdapter(); 
        }
        //  To add support for other language
        throw new IllegalArgumentException("Sorry guy this language is not yet supported: " + langId);
    }

    
    
}
