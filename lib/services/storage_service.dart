import 'package:shared_preferences/shared_preferences.dart';

class StorageService {
  static late SharedPreferences _prefs;

  static Future<void> init() async {
    _prefs = await SharedPreferences.getInstance();
  }

  static Future<void> saveCredentials(String url, String username, String appPassword, String siteName, String logoUrl) async {
    await _prefs.setString('wp_url', url);
    await _prefs.setString('wp_username', username);
    await _prefs.setString('wp_app_password', appPassword);
    await _prefs.setString('site_name', siteName);
    await _prefs.setString('logo_url', logoUrl);
    await _prefs.setBool('is_logged_in', true);
  }

  static bool isLoggedIn() {
    return _prefs.getBool('is_logged_in') ?? false;
  }

  static String getWpUrl() => _prefs.getString('wp_url') ?? '';
  static String getUsername() => _prefs.getString('wp_username') ?? '';
  static String getAppPassword() => _prefs.getString('wp_app_password') ?? '';
  static String getSiteName() => _prefs.getString('site_name') ?? 'OneClick Site';
  static String getLogoUrl() => _prefs.getString('logo_url') ?? '';

  static Future<void> logout() async {
    await _prefs.clear();
  }
}
