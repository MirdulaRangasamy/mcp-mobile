package com.exterro.mobile.tools;


import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

@Component
public class MobileDeviceTools {

    @McpTool(name="checkConnection",description = "Check the mobile device connectivity status")
    public String checkConnection(String deviceName) {
        return "Device " + deviceName + " is connected via 5G.";
    }
    
    @McpTool(name="getBatteryLevel",description = "Get the battery level of a mobile device")
    public String getBatteryLevel(String deviceId) {
        return "The battery level for " + deviceId + " is 85%.";
    }
}