import 'dart:convert';
import 'dart:io';
import 'package:dio/dio.dart';
import 'storage_service.dart';

class ApiService {
  static Dio _getDio() {
    final baseUrl = StorageService.getWpUrl();
    final username = StorageService.getUsername();
    final appPassword = StorageService.getAppPassword();
    
    final basicAuth = 'Basic ' + base64Encode(utf8.encode('$username:$appPassword'));

    return Dio(BaseOptions(
      baseUrl: baseUrl.endsWith('/') ? baseUrl : '$baseUrl/',
      headers: {
        'Authorization': basicAuth,
        'Content-Type': 'application/json',
      },
      connectTimeout: const Duration(seconds: 15),
      receiveTimeout: const Duration(seconds: 15),
    ));
  }

  static Future<Map<String, dynamic>> fetchSiteInfo() async {
    try {
      final dio = _getDio();
      final response = await dio.get('wp-json/oneclick/v1/site-info');
      return response.data;
    } catch (e) {
      throw Exception('Failed to fetch site info: $e');
    }
  }

  static Future<List<dynamic>> fetchCategories() async {
    try {
      final dio = _getDio();
      final response = await dio.get('wp-json/oneclick/v1/categories');
      return response.data;
    } catch (e) {
      throw Exception('Failed to fetch categories: $e');
    }
  }

  static Future<Map<String, dynamic>> uploadMedia(File imageFile) async {
    try {
      final dio = _getDio();
      String fileName = imageFile.path.split('/').last;
      FormData formData = FormData.fromMap({
        'file': await MultipartFile.fromFile(imageFile.path, filename: fileName),
      });

      final response = await dio.post(
        'wp-json/oneclick/v1/upload-media',
        data: formData,
        options: Options(headers: {'Content-Type': 'multipart/form-data'}),
      );
      return response.data;
    } catch (e) {
      throw Exception('Failed to upload media: $e');
    }
  }

  static Future<Map<String, dynamic>> createPost({
    required String title,
    required String content,
    required int categoryId,
    required int mediaId,
    required String status,
  }) async {
    try {
      final dio = _getDio();
      final response = await dio.post(
        'wp-json/oneclick/v1/create-post',
        data: {
          'title': title,
          'content': content,
          'category_id': categoryId,
          'featured_media_id': mediaId,
          'status': status,
        },
      );
      return response.data;
    } catch (e) {
      throw Exception('Failed to create post: $e');
    }
  }
}
