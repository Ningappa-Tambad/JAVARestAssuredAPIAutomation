package core;


//check
public enum StatusCode
{

    SUCCESS(200, "The request is successed"),
    CREATED(201, "The resource is created successfully"),
    NO_CONTENT(204, "The request is successed but no content to return"),
    BAD_REQUEST(400, "The request is invalid"),
    UNAUTHORIZED(401, "The request requires user authentication"),
    FORBIDDEN(403, "The server understood the request, but refuses to authorize it"),
    NOT_FOUND(404, "The requested resource could not be found"),
    INTERNAL_SERVER_ERROR(500, "The server encountered an unexpected condition"),
    SERVICE_UNAVAILABLE(503, "The server is currently unable to handle the request");

//added comment

    //Added code
    public final int code;
    private final String message;

    StatusCode(int code, String message)
    {
        this.code = code;
        this.message = message;
    }

}
