package com.ms.user.producers;

import com.ms.user.dtos.requests.EmailRequestDTO;
import com.ms.user.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value(value = "${broker.queue.email.name}")
    private String routingKey;

    public void publishMessageEmail(UserEntity userEntity) {
        EmailRequestDTO emailRequestDTO = new EmailRequestDTO();
        emailRequestDTO.setUserId(userEntity.getUserId());
        emailRequestDTO.setEmailTo(userEntity.getEmail());
        emailRequestDTO.setSubject("Cadastro Realizado com Sucesso");
        emailRequestDTO.setText("""
    %s, seja Bem Vindo(a)!
    Agradecemos o seu cadastro, aproveite agora todos os benefícios da nossa plataforma.
    """.formatted(userEntity.getName()));

        rabbitTemplate.convertAndSend("", routingKey, emailRequestDTO);
    }
}