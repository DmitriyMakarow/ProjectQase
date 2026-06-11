package models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class TestCaseRs {
    @SerializedName("status")
    @Expose
    public boolean status;
    @SerializedName("result")
    @Expose
    public TestCaseResult result;
}
