package com.ejemplo.registro_de_usuario.service;

import com.ejemplo.registro_de_usuario.reposito.Usuario;
import com.ejemplo.registro_de_usuario.repository.UsuarioRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class UsuarioRepositoryImpl implements UsuarioRepository {
    @Override
    public Optional<Usuario> findByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public boolean existsByEmail(String email) {
        return false;
    }

    @Override
    public boolean notifyAll(Object email) {
        return false;
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<com.ejemplo.registro_de_usuario.repository.Usuario> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public com.ejemplo.registro_de_usuario.repository.Usuario getOne(Long aLong) {
        return null;
    }

    @Override
    public com.ejemplo.registro_de_usuario.repository.Usuario getById(Long aLong) {
        return null;
    }

    @Override
    public com.ejemplo.registro_de_usuario.repository.Usuario getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> S save(S entity) {
        return null;
    }

    @Override
    public <S extends com.ejemplo.registro_de_usuario.repository.Usuario> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<com.ejemplo.registro_de_usuario.repository.Usuario> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<com.ejemplo.registro_de_usuario.repository.Usuario> findAll() {
        return List.of();
    }

    @Override
    public List<com.ejemplo.registro_de_usuario.repository.Usuario> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(com.ejemplo.registro_de_usuario.repository.Usuario entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends com.ejemplo.registro_de_usuario.repository.Usuario> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<com.ejemplo.registro_de_usuario.repository.Usuario> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<com.ejemplo.registro_de_usuario.repository.Usuario> findAll(Pageable pageable) {
        return null;
    }
}
