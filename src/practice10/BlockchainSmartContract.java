package practice10;

public interface BlockchainSmartContract extends Authenticatable, Auditable {
    boolean executeContract(double gasLimit);
}
