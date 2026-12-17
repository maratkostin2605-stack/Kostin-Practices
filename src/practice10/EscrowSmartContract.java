package practice10;

import java.util.Locale;

public class EscrowSmartContract implements BlockchainSmartContract {
    private final String contractId;
    private final String secretKey;
    private boolean executed;
    private String lastAuditEvent;

    public EscrowSmartContract(String contractId, String secretKey) {
        this.contractId = (contractId == null || contractId.isBlank()) ? "ESC-01" : contractId.trim();
        this.secretKey = (secretKey == null) ? "" : secretKey;
        this.executed = false;
        this.lastAuditEvent = "Створено контракт " + this.contractId;
    }

    @Override
    public boolean verifySignature(String key) {
        boolean ok = key != null && key.equals(secretKey);
        this.lastAuditEvent = "Перевірка підпису для " + contractId + ": " + ok;
        return ok;
    }

    @Override
    public boolean executeContract(double gasLimit) {
        if (gasLimit < 21_000.0) {
            this.lastAuditEvent = "Недостатньо газу (" + gasLimit + ") для " + contractId;
            return false;
        }
        this.executed = true;
        this.lastAuditEvent = String.format(Locale.US, "Контракт %s виконано (gasLimit=%.0f)", contractId, gasLimit);
        return true;
    }

    @Override
    public String getAuditTrail() {
        return lastAuditEvent + " [executed=" + executed + "]";
    }
}
