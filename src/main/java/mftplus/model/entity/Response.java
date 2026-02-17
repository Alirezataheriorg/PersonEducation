package mftplus.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import sun.security.provider.certpath.OCSPResponse;


@AllArgsConstructor
@Data
public class Response {
    private ResponseStatus responseStatus;
    private String message;
    private Object data;

    public Response(ResponseStatus responseStatus, String message) {
        this.responseStatus = responseStatus;
        this.message = message;
    }
}
