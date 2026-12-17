package practice09;

public class DataCenterCluster {
    private final String clusterLocation;
    private final ServerNode[] nodes;
    private int nodeCount;

    public DataCenterCluster(String clusterLocation, int capacity) {
        this.clusterLocation = (clusterLocation == null || clusterLocation.isBlank())
                ? "EU-Central"
                : clusterLocation.trim();
        this.nodes = new ServerNode[Math.max(1, capacity)];
        this.nodeCount = 0;
    }

    public boolean addNode(ServerNode node) {
        if (node == null || nodeCount >= nodes.length) {
            return false;
        }
        nodes[nodeCount++] = node;
        return true;
    }

    public boolean deployContainer(int requiredRamGb) {
        if (requiredRamGb <= 0) {
            return false;
        }
        for (int i = 0; i < nodeCount; i++) {
            if (nodes[i].isOnline() && nodes[i].getFreeRamGb() >= requiredRamGb) {
                return nodes[i].allocateRam(requiredRamGb);
            }
        }
        return false;
    }

    public String getClusterLocation() {
        return clusterLocation;
    }

    public int getNodeCount() {
        return nodeCount;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("DataCenterCluster{location='");
        sb.append(clusterLocation).append("', nodes=[");
        for (int i = 0; i < nodeCount; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(nodes[i]);
        }
        sb.append("]}");
        return sb.toString();
    }
}
