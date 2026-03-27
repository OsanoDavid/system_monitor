package com.sme.manager.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class NetworkData {

    @JsonProperty("Destination Port")
    private int destinationPort;

    @JsonProperty("Flow Duration")
    private long flowDuration;

    @JsonProperty("Total Fwd Packets")
    private int totalFwdPackets;

    @JsonProperty("Total Backward Packets")
    private int totalBackwardPackets;

    @JsonProperty("Flow Bytes/s")
    private double flowBytesPerSec;

    @JsonProperty("Flow Packets/s")
    private double flowPacketsPerSec;

    // Default constructor for Jackson
    public NetworkData() {}

    // Standard Getters and Setters
    public int getDestinationPort() { return destinationPort; }
    public void setDestinationPort(int destinationPort) { this.destinationPort = destinationPort; }

    public long getFlowDuration() { return flowDuration; }
    public void setFlowDuration(long flowDuration) { this.flowDuration = flowDuration; }

    public int getTotalFwdPackets() { return totalFwdPackets; }
    public void setTotalFwdPackets(int totalFwdPackets) { this.totalFwdPackets = totalFwdPackets; }

    public int getTotalBackwardPackets() { return totalBackwardPackets; }
    public void setTotalBackwardPackets(int totalBackwardPackets) { this.totalBackwardPackets = totalBackwardPackets; }

    public double getFlowBytesPerSec() { return flowBytesPerSec; }
    public void setFlowBytesPerSec(double flowBytesPerSec) { this.flowBytesPerSec = flowBytesPerSec; }

    public double getFlowPacketsPerSec() { return flowPacketsPerSec; }
    public void setFlowPacketsPerSec(double flowPacketsPerSec) { this.flowPacketsPerSec = flowPacketsPerSec; }

    public void setSourceIp(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSourceIp'");
    }

    public String getSourceIp() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSourceIp'");
    }
}