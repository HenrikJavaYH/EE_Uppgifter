package org.HenrikJavaYH.studentpackage;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("dev")  //@Primary = Spring använder den som default/standard
@Service
public class InMemoryStudentService implements StudentService {


    @Override
    public String getStudentInfo(long id) {
        return "Hello from InMemory (id = " + id + ")";
    }
}
