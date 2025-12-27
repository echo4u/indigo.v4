package indigo.v4.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import v3.venus.VenusPack;

public class IndigoPack extends VenusPack {
    
    @JsonInclude(JsonInclude.Include.NON_NULL) public String USR_ID;
    @JsonInclude(JsonInclude.Include.NON_NULL) public String GRP1_CD;
    @JsonInclude(JsonInclude.Include.NON_NULL) public String GRP2_CD;
    @JsonInclude(JsonInclude.Include.NON_NULL) public String CNT_CD;

    @JsonInclude(JsonInclude.Include.NON_NULL) public String USR_NM;
    @JsonInclude(JsonInclude.Include.NON_NULL) public String CNT_NM;
    @JsonInclude(JsonInclude.Include.NON_NULL) public String GRP1_NM;

    @Override
    public void encode() {
        USR_ID = null;
        GRP1_CD = null;
        GRP2_CD = null;
        CNT_CD = null;

        USR_NM = null;
        CNT_NM = null;
        GRP1_NM = null;
    }
    
}
