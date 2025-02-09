package com.soap.common;

public class HttpJsonResult {
    /**
     * 0：成功
     * -1：失败
     */
    public int jsonCode=0;
    /**
     * 错误信息
     */
    public String jsonMsg="";
    /**
     * 返回字符串数据
     */
    public String responseMsg="";
    /**
     * 返回对象
     */
    public Object obj;
    public int getJsonCode() {
        return jsonCode;
    }

    public void setJsonCode(int jsonCode) {
        this.jsonCode = jsonCode;
    }

    public String getJsonMsg() {
        return jsonMsg;
    }

    public void setJsonMsg(String jsonMsg) {
        this.jsonMsg = jsonMsg;
    }

    public String getResponseMsg() {
        return responseMsg;
    }

    public void setResponseMsg(String responseMsg) {
        this.responseMsg = responseMsg;
    }

    public Object getObj() {
        return obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }
}
