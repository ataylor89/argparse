package argparse;

public abstract class Argument {

    protected static abstract class Builder {

        public String description;
        public boolean required;
        public String value;

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder required(boolean required) {
            this.required = required;
            return this;
        }

        public Builder value(String value) {
            this.value = value;
            return this;
        }
    }

    protected String description;
    protected boolean required;
    protected String value;

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public boolean isRequired() {
        return required;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
