package com.romanpulov.violetnotecore.Model;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class PassNote2 {

    public final static String ATTR_SYSTEM = "system";
    public final static String ATTR_USER = "user";
    public final static String ATTR_PASSWORD = "password";
    public final static String ATTR_URL = "url";
    public final static String ATTR_INFO = "info";
    public final static String ATTR_LABEL = "label";
    public final static String ATTR_CREATED_DATE = "created date";
    public final static String ATTR_MODIFIED_DATE = "modified date";
    public final static String ATTR_ATTRIBUTES  = "attributes";

    private String system;

    private String user;

    private String password;

    private String url;

    private String info;

    private LabelType label;

    private Date createdDate;

    private Date modifiedDate;

    private List<PassDataAttribute> attributes;

    public String getSystem() {
        return system;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public LabelType getLabel() {
        return label;
    }

    public void setLabel(LabelType label) {
        this.label = label;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public List<PassDataAttribute> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<PassDataAttribute> passDataAttributes) {
        this.attributes = passDataAttributes;
    }

    public static PassNote2 createEmpty() {
        return new PassNote2(
                null,
                null,
                null,
                null,
                null,
                null,
                new Date(),
                new Date()
        );
    }

    public PassNote2() {}

    public PassNote2(String system, String user, String password, String url, String info, LabelType label, Date createdDate, Date modifiedDate) {
        this.system = system;
        this.user = user;
        this.password = password;
        this.url = url;
        this.info = info;
        this.label = label;
        this.createdDate = createdDate;
        this.modifiedDate = modifiedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PassNote2 passNote2 = (PassNote2) o;
        return system.equals(passNote2.system) &&
                user.equals(passNote2.user) &&
                password.equals(passNote2.password) &&
                ((url == null && passNote2.url == null) || ((url != null) && (url.equals(passNote2.url)))) &&
                ((info == null && passNote2.info == null) || ((info != null) && (info.equals(passNote2.info)))) &&
                ((label == null && passNote2.label == null) || ((label != null) && (label.equals(passNote2.label)))) &&
                ((attributes == null && passNote2.attributes == null) || ((attributes != null) && (attributes.equals(passNote2.attributes))));
    }

    @Override
    public int hashCode() {
        return Objects.hash(system, user);
    }

    @Override
    public String toString() {
        return "PassNote2{" +
                "system='" + getSystem() + '\'' +
                ", user='" + getUser() + '\'' +
                ", password='" + getPassword() + '\'' +
                ", url='" + getUrl() + '\'' +
                ", info='" + getInfo() + '\'' +
                ", label='" + getLabel() + '\'' +
                ", createdDate=" + getCreatedDate() +
                ", modifiedDate=" + getModifiedDate() +
                (Objects.isNull(attributes) ? ", no passDataAttributes" :", passDataAttributes=" + getAttributes()) +
                '}';
    }
}
