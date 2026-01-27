package com.plugintoggle;

import lombok.Getter;
import lombok.Value;

@Value
public class PluginData
{
    String name;
    Boolean enabled;
}
