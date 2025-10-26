import 'package:flutter/material.dart';
import 'package:local_notifications/services/local_notify_service.dart';
import 'package:local_notifications/services/work_manager_service.dart';
import 'package:local_notifications/views/home_view.dart';
import 'package:timezone/data/latest.dart' as tz;
import 'package:workmanager/workmanager.dart';

@pragma('vm:entry-point')
void actionTask() {
  Workmanager().executeTask((taskName, inputData) async {
    await LocalNotifyService.showBasicNotification();
    print("✅ Workmanager task executed: $taskName");
    return Future.value(true);
  });
}

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  tz.initializeTimeZones();
  Workmanager().initialize(actionTask, isInDebugMode: true);
  await LocalNotifyService.initLocalNotify();

  Future.delayed(const Duration(seconds: 1), () {
    Workmanager().registerOneOffTask("id1", "Show Notification Task");
  });
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  // This widget is the root of your application.
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      home: Scaffold(
        appBar: AppBar(
          backgroundColor: Colors.deepOrangeAccent,

          title: Text(
            "Local Notifications",
            style: TextStyle(color: Colors.black, fontSize: 25),
          ),
          leading: Icon(Icons.notifications),
        ),
        body: HomeView(),
      ),
    );
  }
}
