    package com.example.demo

    import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
    import org.springframework.jms.annotation.JmsListener
    import org.springframework.stereotype.Component

    @Component
    class Consumer{

        @Component
        @ConditionalOnProperty( name ="sms.enable.value" , havingValue = "true")
        static class SmsListner{
            @JmsListener(id = "smsId" , destination = "BROADCAST.TOPIC")
            public void hello(String msg)
            {
                println("sms listner pinged Successfully...!")
            }

        }

        @Component
        @ConditionalOnProperty(name="email.enable.value" , havingValue = "true")
        static class emailListener
        {
            @JmsListener(id = "emailId",destination = "BROADCAST.TOPIC")
            public void hello(String msg)
            {
                println("Email is Pinged Successfully")
            }
        }


    }