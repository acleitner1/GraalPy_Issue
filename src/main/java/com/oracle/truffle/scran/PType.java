package com.oracle.truffle.scran; 


public enum PType {

    BOOLEAN(0, "bool"),
    BYTE(1, "byte"),
    SHORT(2, "short"),
    CHAR(2, "char"),
    FLOAT(4, "float"),
    INT(4, "int"),
    LONG(8, "long"),
    DOUBLE(8, "double");

    public int size;// number of byres
    public String name;// type name

    PType(int numBytes, String name) {
        this.size = numBytes;
        this.name = name;
    }

    public int getSize() {
        return this.size;
    }

    public String getName() {
        return this.name;
    }

    /**
     * Return corresponding PType for a given typename
     * 
     * @param name
     * @return
     */
    public static PType getPType(String name) {
        for (PType pType : PType.values()) {
            if (pType.getName().equals(name)) {
                return pType;
            }
        }
        // return largest type if nothing found
        return LONG;
    }

    /*
     * Returns the type name with the larger size
     */
    public static String getMax(PType typeA, PType typeB) {
        if (typeA.getSize() > typeB.getSize()) {
            return typeA.getName();
        } else {
            return typeB.getName();
        }
    }

    /**
     * Compares two types and returns the larger one.
     * The type enum contains types in order of their size.
     * 
     * @return
     */
    public static String getLargerType(String previous, String current) {
        return getMax(getPType(previous), getPType(current));
    }
}