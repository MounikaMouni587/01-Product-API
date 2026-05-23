package in.ashokit.__Product_API.exception;

public class NoProductCategoriesFound extends RuntimeException{

    public NoProductCategoriesFound(){

    }

    public NoProductCategoriesFound(String msg){
        super(msg);
    }
}
