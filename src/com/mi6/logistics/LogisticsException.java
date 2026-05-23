package com.mi6.logistics;

class InvalidWeightException extends Exception {
    String errorID;
    public InvalidWeightException(String message, String errorID) {
        super(message);
        this.errorID = errorID;
    }

    public String getErrorID() {
        return errorID;
    }
}

class NullPointerException extends Exception{
    public NullPointerException(String message)
    {
        super(message);
    }
}

class ArithmeticException extends Exception {
    public ArithmeticException(String message) {
        super(message);
    }
}
