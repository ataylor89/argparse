package argparse;

import java.util.ArrayList;
import java.util.List;

public class Groups {
    
    private List<Group> groups;

    public Groups() {
        groups = new ArrayList<>();
    }

    public void add(Group group) {
        groups.add(group);
    }

    public void add(String name, Policy policy, Argument ... arguments) {
        groups.add(new Group(name, policy, arguments));
    }

    public List<Group> get() {
        return groups;
    }

    public void checkPolicies() throws ParseException {
        for (Group group : groups) {
            if (!group.compliesWithPolicy()) {
                String name = group.getName();
                throw new ParseException("Group \"" + name + "\" does not comply with its policy");
            }
        }
    }
}
