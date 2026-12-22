package rest;

public class ResponseRest {
    private int code;
    private String type;
    private String message;

    public ResponseRest(int code, String type, String message) {
        this.code = code;
        this.type = type;
        this.message = message;
    }
    public ResponseRest () {

    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
//сериализиция и десериализация (почитать). Писать запросы, постовые, гетовые и тд