import com.example.model.Machine;
import com.example.model.MachineType;
import com.example.repositories.jpa.MachineRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// SpringExtension.class provides set of utilities that allows us to initialize Spring context
// We need to specify file that contains beans configuration prefix: classpath is required
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "classpath:data-access.xml")
class SpringContextAndJpaRepositoriesIntegrationTests {

    @Autowired
    MachineRepository machineJpaRepositoryUnderTest;

    @Test
    void initSpringContextTest() {}

    @Test
    @Transactional
    void checkHowTransactionalAnnotationWorksInTest() {
//        List<Machine> beforeDelete = machineJpaRepositoryUnderTest.findAll();
//        assertEquals(12, beforeDelete.size());
//        machineJpaRepositoryUnderTest.deleteAll();
//        List<Machine> afterDelete = machineJpaRepositoryUnderTest.findAll();
//        assertEquals(0, afterDelete.size());
    }

    @Test
    void doesTransactionRollbacksTest() {
        Pageable pageable = PageRequest.of(0, 3, Sort.by("name").ascending());
        Page<Machine> result = machineJpaRepositoryUnderTest.findByNameContainingAndTypeIn("", List.of(MachineType.SPRAYER), pageable);
        System.out.println(result);
        System.out.println(result.getTotalElements());
        List<Machine> machines = result.getContent();
        for (int i = 0; i < machines.size(); i++) {
            System.out.println(machines.get(i).getName());
        }
    }
}
