package com.projeto.bffagendadortarefas.infrastructure.client;


import com.projeto.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.projeto.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.projeto.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.projeto.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.projeto.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.projeto.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.projeto.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name= "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    void enviarEmail(@RequestBody TelefoneDTOResponse dto);


}
