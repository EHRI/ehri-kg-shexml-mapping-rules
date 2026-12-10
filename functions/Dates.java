import java.net.URI;
import java.net.URISyntaxException;

public class Dates {

    /**
     * The path of an entity's date, with its EDTF value as the last segment.
     * An EDTF interval's "/" becomes "_", so that e.g. "1942/1944" doesn't
     * read as nested segments, and anything else not allowed in a path is
     * percent-encoded, e.g. the "?" of an uncertain "1942?".
     */
    public String datePath(String entityId, String edtf) throws URISyntaxException {
        return new URI(null, null, entityId + "/dates/" + edtf.replace("/", "_"), null).getRawPath();
    }
}
