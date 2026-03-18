package com.example.documentReadingService.service;
import com.example.documentReadingService.Application;
import com.example.documentReadingService.Entity.FileData;
import com.example.documentReadingService.Entity.Metadata;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.Bucket;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.ListBucketsResponse;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Response;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
@Service
public class DocumentRead {
        private final Application application;
        private final S3Client s3Client;

        public DocumentRead(S3Client s3Client, Application application) {
        this.s3Client = s3Client;
        this.application = application;
    }
        @Value("${bucket.name}")
        private String bucketName;
    
    public List<String> listBuckets() {
        ListBucketsResponse response = s3Client.listBuckets();
        return response.buckets().stream()
                .map(Bucket::name)
                .collect(Collectors.toList());
    }
    public List<String> getData() {
         List<String> files = new ArrayList<>();  
         //get file Name 
         ListObjectsV2Response response = s3Client.listObjectsV2(ListObjectsV2Request.builder().bucket(bucketName).build());
         response.contents().forEach(obj -> files.add(obj.key()));
         for(var x:files){
         GetObjectRequest request = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(x)
                    .build(); 
          InputStream inputStream = s3Client.getObject(request);
           // Step 3: Convert to byte array
           try{
          byte[] data = inputStream.readAllBytes();
            ObjectMapper mapper = new ObjectMapper();
            Metadata metadata = mapper.readValue(data, Metadata.class);
         
          System.out.println(metadata.getFiles());
          for(FileData x1:metadata.getFiles()){
            System.out.println(x1.getFileName());
          }
           }catch(Exception ex){
            ex.printStackTrace();
           }
         }   
        //  ListObjectsV2Response response = s3Client.listObjectsV2(ListObjectsV2Request.builder().bucket(bucketName).build());
        //  System.out.println(response);
        //  response.contents().forEach(obj -> files.add(obj.key()));
        //   readFileData(files);
          
        //  System.out.println(response+"--------");
        //  
    
  return files;
}
}
