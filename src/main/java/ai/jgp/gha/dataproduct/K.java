package ai.jgp.gha.dataproduct;

/**
 * Application constants.
 */
public class K {

    public static final String VERSION = "0.8.6";

    public static final String DEFAULT_CATALOG = "default";

    /**
     * The conventional products directory in the org's data-product repos.
     * {@code resolveRelativeDir} falls back to it when git cannot resolve a
     * repo root (#80); see the comment at that fallback for why it is kept.
     */
    public static final String DEFAULT_PRODUCTS_DIR = "podem";

    public static final String ENV_FILE = "ZEENEA_FILE";
    public static final String ENV_DIR = "ZEENEA_DIR";
    public static final String ENV_TENANT = "ZEENEA_TENANT";
    public static final String ENV_API_KEY = "ZEENEA_API_KEY";
    public static final String ENV_CATALOG = "ZEENEA_CATALOG";
    public static final String ENV_URL = "ZEENEA_URL";

    public static final String BASE_URL_TEMPLATE = "https://%s.zeenea.app";
    public static final String UPLOAD_PATH = "/api/synchronization/data-product-uploads";

    public static final String HEADER_API_SECRET = "X-API-SECRET";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_KMS_ENCRYPTION = "x-amz-server-side-encryption";
    public static final String HEADER_KMS_KEY_ID = "x-amz-server-side-encryption-aws-kms-key-id";

    public static final int POLL_INTERVAL_MS = 2000;
    public static final int POLL_MAX_RETRIES = 60;

    // OORS ObservabilityResults envelope (#43, #81). v0.2.0 is the fleet
    // standard; the fields the dispatcher emits did not change from v0.1.0
    // (v0.2.0 only adds optional customProperties/relatesTo).
    public static final String OORS_API_VERSION = "v0.2.0";
    public static final String OORS_KIND = "ObservabilityResults";
    public static final String OORS_SOURCE_PROCESS = "zeenea-sync";
    public static final String OORS_SOURCE_VENDOR = "dispatcher";

    // Zeenea HTTP timeouts and retry budget (#77). A hung endpoint must not
    // stall a GitHub Actions run; the upload PUT gets the longest request
    // budget because it carries the whole bundle.
    public static final long ZEENEA_CONNECT_TIMEOUT_MS = 10_000;
    public static final long ZEENEA_REQUEST_TIMEOUT_MS = 30_000;
    public static final long ZEENEA_UPLOAD_REQUEST_TIMEOUT_MS = 120_000;
    public static final int ZEENEA_ATTEMPTS = 3;
    public static final long ZEENEA_BACKOFF_MS = 2_000;

    // Kafka
    public static final String ENV_KAFKA_BROKER = "KAFKA_BROKER_URL";
    public static final String ENV_KAFKA_USER = "KAFKA_USERNAME";
    public static final String ENV_KAFKA_PASSWORD = "KAFKA_PASSWORD";
    // Authoring tenant's org UUID, stamped as the x-org-id header on every
    // descriptors record (CC issue #81 header contract). Required whenever
    // Kafka is configured — CC drops header-less records.
    public static final String ENV_ORG_ID = "X_ORG_ID";
    // Workbench-committed metadata next to the specs; carries `orgId:` (#49).
    // Flag/env act as overrides — this file is the zero-setup default.
    public static final String ORG_METADATA_FILE = ".workbench.yaml";
    public static final String KAFKA_HEADER_ORG_ID = "x-org-id";
    // Marks a record's payload kind (#55); bundle records carry BUNDLE_KIND.
    public static final String KAFKA_HEADER_KIND = "x-content-kind";
    public static final String BUNDLE_KIND = "dataproduct-bundle-zip";
    public static final String KAFKA_TOPIC_DESCRIPTORS = "controlcenter.dataproduct.descriptors";
    // The full descriptor ZIP bundle (all ODPS + ODCS, byte-identical to the
    // Zeenea upload), published per product for the CC's contract ingest
    // (#55, controlcenter#109). Separate topic keeps YAML consumers untouched.
    public static final String KAFKA_TOPIC_BUNDLES = "controlcenter.dataproduct.bundles";
    // Per-asset Zeenea sync-status events (#35), consumed by svc (#758).
    public static final String KAFKA_TOPIC_CATALOG_FEEDBACK = "workbench.catalog.feedback";

    private K() {
    }
}
