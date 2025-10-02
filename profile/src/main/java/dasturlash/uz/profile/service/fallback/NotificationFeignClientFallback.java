package dasturlash.uz.profile.service.fallback;

import dasturlash.uz.profile.dto.notification.NotificationDTO;
import dasturlash.uz.profile.service.NotificationFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class NotificationFeignClientFallback implements NotificationFeignClient {
    @Override
    public ResponseEntity<List<NotificationDTO>> getNotificationsByPhoneNumber(String phoneNumber) {
        return ResponseEntity.ok(List.of());
    }
}
