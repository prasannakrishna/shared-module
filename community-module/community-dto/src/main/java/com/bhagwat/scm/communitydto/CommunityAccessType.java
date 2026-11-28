package com.bhagwat.scm.communitydto;

public enum CommunityAccessType {
    PRIVATE("PRV", "Private access, visible only to members"),
    PUBLIC("PUB", "Public access, visible to everyone");

    private final String code;
    private final String description;

    CommunityAccessType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    // Optional: Lookup by code
    public static CommunityAccessType fromCode(String code) {
        for (CommunityAccessType type : values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No CommunityAccessType with code: " + code);
    }
}
