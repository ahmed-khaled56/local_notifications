import 'package:local_notifications/services/local_notify_service.dart';
import 'package:workmanager/workmanager.dart';

@pragma('vm:entry-point')
void actionTask() {
  Workmanager().executeTask((taskName, inputData) async {
    LocalNotifyService.showBasicNotification();
    return Future.value(true);
  });
}

class WorkManagerService {
  Future<void> registerMyTask() async {
    await Workmanager().registerOneOffTask("id1", "Show Notification Task");
  }

  void cancelTask({required String id}) {
    Workmanager().cancelByUniqueName(id);
  }
}
