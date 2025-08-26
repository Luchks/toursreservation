#!/bin/bash

# Base package
BASE_DIR="."

# Crear estructura de directorios
mkdir -p $BASE_DIR/data/repository
mkdir -p $BASE_DIR/data/model
mkdir -p $BASE_DIR/domain/model
mkdir -p $BASE_DIR/domain/repository
mkdir -p $BASE_DIR/domain/usecase
mkdir -p $BASE_DIR/presentation/viewmodel
mkdir -p $BASE_DIR/presentation/ui
mkdir -p $BASE_DIR/presentation/navigation

# Crear archivos vacíos
touch $BASE_DIR/data/repository/UserRepositoryImpl.kt
touch $BASE_DIR/data/model/UserEntity.kt
touch $BASE_DIR/domain/model/User.kt
touch $BASE_DIR/domain/repository/UserRepository.kt
touch $BASE_DIR/domain/usecase/GetUserUseCase.kt
touch $BASE_DIR/presentation/viewmodel/UserViewModel.kt
touch $BASE_DIR/presentation/ui/MainScreen.kt
touch $BASE_DIR/presentation/ui/SplashScreen.kt
touch $BASE_DIR/presentation/ui/LoginScreen.kt
touch $BASE_DIR/presentation/ui/HomeScreen.kt
touch $BASE_DIR/presentation/navigation/AppNavGraph.kt
touch $BASE_DIR/presentation/navigation/BottomNavItem.kt

echo "✅ Estructura de Clean Architecture creada en: $BASE_DIR"
