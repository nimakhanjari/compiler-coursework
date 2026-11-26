package main.symbolTable.types;

import java.util.*;

/**
 * Struct/Union type
 */
public class StructType extends Type {
    private String tag;
    private boolean isUnion;
    private List<Member> members;
    private boolean isComplete;

    public static class Member {
        private String name;
        private Type type;
        private int offset;

        public Member(String name, Type type, int offset) {
            this.name = name;
            this.type = type;
            this.offset = offset;
        }

        public String getName() {
            return name;
        }

        public Type getType() {
            return type;
        }

        public int getOffset() {
            return offset;
        }
    }

    public StructType(String tag, boolean isUnion) {
        this.tag = tag;
        this.isUnion = isUnion;
        this.members = new ArrayList<>();
        this.isComplete = false;
    }

    public void addMember(String name, Type type) {
        int offset = 0;
        if (!isUnion && !members.isEmpty()) {
            Member lastMember = members.get(members.size() - 1);
            offset = lastMember.offset + lastMember.type.getSize();
        }
        members.add(new Member(name, type, offset));
    }

    public Member getMember(String name) {
        for (Member member : members) {
            if (member.name.equals(name)) {
                return member;
            }
        }
        return null;
    }

    public String getTag() {
        return tag;
    }

    public boolean isUnion() {
        return isUnion;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setComplete(boolean complete) {
        isComplete = complete;
    }

    @Override
    public boolean isStruct() {
        return true;
    }

    @Override
    public boolean isComplete() {
        return isComplete;
    }

    @Override
    public boolean isCompatibleWith(Type other) {
        if (!(other instanceof StructType)) {
            return false;
        }

        StructType otherStruct = (StructType) other;

        // Same tag and kind
        return tag != null && tag.equals(otherStruct.tag) && isUnion == otherStruct.isUnion;
    }

    @Override
    public int getSize() {
        if (!isComplete) {
            return -1;
        }

        if (isUnion) {
            // Union size is the size of the largest member
            int maxSize = 0;
            for (Member member : members) {
                maxSize = Math.max(maxSize, member.type.getSize());
            }
            return maxSize;
        } else {
            // Struct size is the sum of all members (simplified, no padding)
            if (members.isEmpty()) {
                return 0;
            }
            Member lastMember = members.get(members.size() - 1);
            return lastMember.offset + lastMember.type.getSize();
        }
    }

    @Override
    public String toString() {
        return (isUnion ? "union" : "struct") + (tag != null ? " " + tag : "");
    }
}
