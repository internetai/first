package com.smarthome.pojo.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Curtain extends BaseDevice {
    private String openPercent;
    private String autoMode;
}