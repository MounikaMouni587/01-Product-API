package in.ashokit.__Product_API.exception;

public class NoProductsFoundException extends RuntimeException{

    public NoProductsFoundException(){

    }
    public NoProductsFoundException(String msg){
        super(msg);
    }
}
