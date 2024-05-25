package com.accenture.techpubs.aws;

import com.accenture.techpubs.rest.RESTClient;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

@Log4j2
public abstract class CloudStorageUtils {

    protected String urlCloudProvider;

    public CloudStorageUtils(String urlCloudProvider) {
        this.urlCloudProvider = urlCloudProvider;
    }

    public String uploadFile(String bucketName, String key, MultipartFile file) {
        Map<String, String> queryString = new HashMap<String, String>();
        queryString.put("bucketName", bucketName);
        queryString.put("key", key);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        LinkedMultiValueMap<String, String> headerMap = new LinkedMultiValueMap<>();
        headerMap.add("Content-disposition", "form-data; name=file; filename=" + file.getOriginalFilename());
        headerMap.add("Content-type", "multipart/form-data");
        try {
            HttpEntity<byte[]> doc = new HttpEntity<byte[]>(file.getBytes(), headerMap);

            LinkedMultiValueMap<String, Object> multipartReqMap = new LinkedMultiValueMap<>();
            multipartReqMap.add("file", doc);

            String urlCompleted = urlCloudProvider + "/cloud-manager/v1/uploadFile";
            UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(urlCompleted)
                    // Add query parameter
                    .queryParam("bucketName", bucketName)
                    .queryParam("key", key);
            URI urlFinal = builder.build().toUri();
            HttpEntity<LinkedMultiValueMap<String, Object>> reqEntity = new HttpEntity<>(multipartReqMap, headers);
            RestTemplate restTemplate = new RestTemplate();

            ResponseEntity<String> resE = restTemplate.exchange(urlFinal, HttpMethod.POST, reqEntity, String.class);
            return resE.getBody();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return "ERRORE";
        }
    };

    public String generatePresignedUrl(String url) {
        Map<String, String> queryString = new HashMap<String, String>();
        queryString.put("url", url);
        RESTClient<Object, String> client = new RESTClient<>(null,
                urlCloudProvider + "/cloud-manager/v1/generatePresignedUrl",
                null, queryString, String.class);
        try {
            return client.executeGET().getBody();
        } catch (URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return "ERRORE";
        }
    };

    public String getUrlFromKey(String bucketName, String key) {
        Map<String, String> queryString = new HashMap<String, String>();
        queryString.put("bucketName", bucketName);
        queryString.put("key", key);
        RESTClient<Object, String> client = new RESTClient<>(null,
                urlCloudProvider + "/cloud-manager/v1/getUrlFromKey",
                null, queryString, String.class);
        try {
            return client.executeGET().getBody();
        } catch (URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return "ERRORE";
        }
    }


}
