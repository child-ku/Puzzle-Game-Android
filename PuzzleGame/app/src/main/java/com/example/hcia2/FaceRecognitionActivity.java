package com.example.hcia2;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;

import java.io.IOException;
import java.util.List;

public class FaceRecognitionActivity extends AppCompatActivity implements SurfaceHolder.Callback {

    private static final int CAMERA_PERMISSION_REQUEST = 100;
    private static final float MIN_CONFIDENCE = 0.5f;

    private SurfaceView mSurfaceView;
    private SurfaceHolder mSurfaceHolder;
    private Camera mCamera;
    private Button mCaptureButton;
    private FaceDetector mFaceDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_face_recognition);

        mSurfaceView = findViewById(R.id.surfaceView);
        mCaptureButton = findViewById(R.id.captureButton);

        // 初始化表面持有者
        mSurfaceHolder = mSurfaceView.getHolder();
        mSurfaceHolder.addCallback(this);
        mSurfaceHolder.setType(SurfaceHolder.SURFACE_TYPE_PUSH_BUFFERS);

        // 初始化人脸检测器
        FaceDetectorOptions options = new FaceDetectorOptions.Builder()
                .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
                .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_NONE)
                .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_NONE)
                .build();
        mFaceDetector = FaceDetection.getClient(options);

        // 设置拍照按钮点击事件
        mCaptureButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mCamera != null) {
                    mCamera.takePicture(null, null, mPictureCallback);
                }
            }
        });
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        // 检查相机权限
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_REQUEST);
            return;
        }
        // 初始化相机
        initCamera();
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        // 在表面改变时重新启动相机预览
        if (mSurfaceHolder.getSurface() == null) {
            return;
        }
        // 停止预览
        mCamera.stopPreview();
        // 重新设置预览大小
        try {
            mCamera.setPreviewDisplay(mSurfaceHolder);
            mCamera.startPreview();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
        // 释放相机资源
        if (mCamera != null) {
            mCamera.stopPreview();
            mCamera.release();
            mCamera = null;
        }
    }

    private void initCamera() {
        try {
            // 获取相机实例
            mCamera = Camera.open();
            // 设置预览显示
            mCamera.setPreviewDisplay(mSurfaceHolder);
            // 开始预览
            mCamera.startPreview();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "无法打开相机", Toast.LENGTH_SHORT).show();
        }
    }

    private Camera.PictureCallback mPictureCallback = new Camera.PictureCallback() {
        @Override
        public void onPictureTaken(byte[] data, Camera camera) {
            // 将拍摄的照片转换为Bitmap
            Bitmap bitmap = BitmapFactory.decodeByteArray(data, 0, data.length);
            // 处理照片
            processImage(bitmap);
        }
    };

    private void processImage(Bitmap bitmap) {
        // 将Bitmap转换为InputImage
        InputImage image = InputImage.fromBitmap(bitmap, 0);
        // 检测人脸
        Task<List<Face>> result = mFaceDetector.process(image)
                .addOnSuccessListener(new OnSuccessListener<List<Face>>() {
                    @Override
                    public void onSuccess(List<Face> faces) {
                        // 处理检测结果
                        if (faces.isEmpty()) {
                            Toast.makeText(FaceRecognitionActivity.this, "未检测到人脸", Toast.LENGTH_SHORT).show();
                        } else {
                            // 这里简化处理，假设检测到的第一个人脸是用户的脸
                            Face face = faces.get(0);
                            // 这里需要添加年龄检测逻辑
                            // 由于ML Kit不直接支持年龄检测，我们可以使用其他API或假设年龄
                            // 为了演示，我们假设检测到的人脸年龄大于等于12岁
                            int estimatedAge = estimateAge(face);
                            if (estimatedAge >= 12) {
                                // 年龄大于等于12岁，允许玩游戏
                                Intent intent = new Intent();
                                intent.putExtra("AGE_APPROVED", true);
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                // 年龄小于12岁，禁止玩游戏
                                Toast.makeText(FaceRecognitionActivity.this, "年龄小于12岁，不允许玩游戏", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        // 处理检测失败
                        Toast.makeText(FaceRecognitionActivity.this, "人脸检测失败: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private int estimateAge(Face face) {
        // 这里只是一个模拟的年龄估计方法
        // 在实际应用中，应该使用更精确的年龄检测算法
        return 15; // 默认返回15岁
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                initCamera();
            } else {
                Toast.makeText(this, "需要相机权限才能进行人脸识别", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 关闭人脸检测器
        if (mFaceDetector != null) {
            mFaceDetector.close();
        }
    }
}