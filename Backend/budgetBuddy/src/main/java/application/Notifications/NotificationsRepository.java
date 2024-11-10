//package application.Notifications;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
///**
// *
// * @author Caleb and Nate
// *
// */
//
//public interface NotificationsRepository extends JpaRepository<Notifications, Long> {
//    Notifications findById(int id);
//
//    List<Notifications> findByUserId(int userId);
//
//    @Transactional
//    void deleteById(int id);
//}
//
