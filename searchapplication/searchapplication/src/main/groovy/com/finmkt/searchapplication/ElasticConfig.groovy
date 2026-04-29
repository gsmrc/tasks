package com.finmkt.searchapplication.config

import org.springframework.context.annotation.Configuration
import org.springframework.data.elasticsearch.client.ClientConfiguration
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager
import java.security.SecureRandom
import java.security.cert.X509Certificate

@Configuration
class ElasticConfig extends ElasticsearchConfiguration {

    @Override
    ClientConfiguration clientConfiguration() {
        // Create a trust manager that does not validate certificate chains
        TrustManager[] trustAllCerts = [
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return null }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                    public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                }
        ] as TrustManager[]

        // Set up the SSL Context to use our "Trust All" manager
        SSLContext sslContext = SSLContext.getInstance("TLS")
        sslContext.init(null, trustAllCerts, new SecureRandom())

        return ClientConfiguration.builder()
                .connectedTo("192.168.0.207:9200")
                .usingSsl(sslContext, { hostname, session -> true })
                .withBasicAuth("elastic", "UoyBipKtB_=UWfhSLY-N")
                .build()
    }
}