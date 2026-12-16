package argparse;

public class PositionalArg {

    public static class Builder {

        private String description;
        private String delimiter;
        private Class type;
        private Class subType;
        private String value;

        private Builder() {
            this.type = String.class;
            this.subType = String.class;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder delimiter(String delimiter) {
            this.delimiter = delimiter;
            return this;
        }

        public Builder type(Class type) {
            this.type = type;
            return this;
        }

        public Builder subType(Class subType) {
            this.subType = subType;
            return this;
        }

        public Builder value(String value) {
            this.value = value;
            return this;
        }

        public PositionalArg build() {
            return new PositionalArg(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private String description;
    private String delimiter;
    private Class type;
    private Class subType;
    private String value;

    private PositionalArg(Builder builder) {
        this.value = builder.value;
        this.description = builder.description;
        this.delimiter = builder.delimiter;
        this.type = builder.type;
        this.subType = builder.subType;
        this.value = builder.value;
    }

    public PositionalArg(String description, String delimiter, Class type, Class subType, String value) {
        this.description = description;
        this.delimiter = delimiter;
        this.type = type;
        this.subType = subType;
        this.value = value;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDelimiter(String delimiter) {
        this.delimiter = delimiter;
    }

    public String getDelimiter() {
        return delimiter;
    }

    public void setType(Class type) {
        this.type = type;
    }

    public Class getType() {
        return type;
    }

    public void setSubType(Class subType) {
        this.subType = subType;
    }

    public Class getSubType() {
        return subType;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
