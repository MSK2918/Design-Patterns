package creational.builder.simplebuilder;

public class HttpRequest {
    private String url;
    private String method;
    private String contentType;
    private String body;

    // private because only this class can use this
    private HttpRequest(HttpRequestBuilder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.contentType = builder.contentType;
        this.body = builder.body;
    }

    static class HttpRequestBuilder {
        private String url;
        private String method;
        private String contentType;
        private String body;

        public HttpRequestBuilder withUrl(String url) {
            this.url = url;
            return this;
        }

        public HttpRequestBuilder withMethod(String method) {
            this.method = method;
            return this;
        }

        public HttpRequestBuilder withContentType (String contentType) {
            this.contentType = contentType;
            return this;
        }

        public HttpRequestBuilder withBody (String body) {
            this.body = body;
            return this;
        }

        public HttpRequest build() {
            return new HttpRequest(this);
        }

    }

    @Override
    public String toString() {
        return "HttpRequest{" +
                "url='" + url + '\'' +
                ", method='" + method + '\'' +
                ", contentType='" + contentType + '\'' +
                ", body='" + body + '\'' +
                '}';
    }
}

// Builder design pattern - Builder with Director
// Director will give some predefined reusable objects
// in our case its createGetRequest() and createPostRequest()
class HttpRequestDirector {

    public static HttpRequest createGetRequest (String url) {
        return new HttpRequest.HttpRequestBuilder()
                .withUrl(url)
                .withMethod("GET")
                .build();
    }

    public static HttpRequest createPostRequest (String url, String jsonBody) {
        return new HttpRequest.HttpRequestBuilder()
                .withUrl(url)
                .withMethod("POST")
                .withBody(jsonBody)
                .withContentType("application/json")
                .build();
    }
}


