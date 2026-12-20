package argparse;

import java.util.ArrayList;
import java.util.List;

public class Groups {
    
    private List<Group> groups;

    public Groups() {
        groups = new ArrayList<>();
    }

    public void addGroup(Group group) {
        groups.add(group);
    }

    public List<Group> getGroups() {
        return groups;
    }

    public void checkPolicies() throws ParseException {
        for (Group group : groups) {
            if (!group.compliesWithPolicy()) {
                throw new ParseException("An argument group does not comply with its policy");
            }
        }
    }
}
