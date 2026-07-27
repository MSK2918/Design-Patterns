package creational.builder.stepbuilder;

interface URLStep {
    MethodStep withUrl (String url);
}

interface MethodStep {
    BodyStep withMethod (String method);
}

interface BodyStep {
    OptionalStep withBody (String body);
}


interface OptionalStep {
    OptionalStep withContentType(String contentType);
    HttpRequest build();
}

public class HttpRequest {
    private String url;
    private String method;
    private String body;
    private String contentType;

    @Override
    public String toString() {
        return "HttpRequest{" +
                "url='" + url + '\'' +
                ", method='" + method + '\'' +
                ", body='" + body + '\'' +
                ", contentType='" + contentType + '\'' +
                '}';
    }

    static class HttpRequestStepBuilder implements URLStep, MethodStep, BodyStep, OptionalStep {
        private HttpRequest request = new HttpRequest();

        @Override
        public BodyStep withMethod(String method) {
            request.method = method;
            return this;
        }

        @Override
        public MethodStep withUrl(String url) {
            request.url = url;
            return this;
        }

        @Override
        public OptionalStep withContentType(String contentType) {
            request.contentType = contentType;
            return this;
        }

        @Override
        public HttpRequest build() {
            return request;
        }

        @Override
        public OptionalStep withBody(String body) {
            request.body = body;
            return this;
        }

        // static method to get first step i.e. URL step
        static URLStep getBuilder () {
            return new HttpRequestStepBuilder();
        }
    }
}