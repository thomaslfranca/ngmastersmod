# Como Testar o Mod

## 1. Instalar Java 17

O mod precisa de Java 17 ou superior. Para instalar no Ubuntu/Debian:

```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

Depois, configure o Java 17 como padrão:

```bash
sudo update-alternatives --config java
# Escolha a opção do Java 17
```

Ou defina a variável JAVA_HOME temporariamente:

```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH
```

## 2. Compilar o Mod

```bash
cd mod
./gradlew build
```

O arquivo `.jar` será gerado em `build/libs/ngmastersmod-1.0.0.jar`

## 3. Executar o Cliente do Minecraft (para desenvolvimento)

```bash
./gradlew runClient
```

Isso vai:
- Baixar o Minecraft 1.20.1
- Baixar o Fabric Loader
- Executar o jogo com o mod carregado

## 4. Usar no TLauncher

1. Compile o mod: `./gradlew build`
2. Copie o arquivo `build/libs/ngmastersmod-1.0.0.jar` para a pasta `mods` do TLauncher
3. Certifique-se de ter o Fabric instalado no TLauncher para a versão 1.20.1
4. Inicie o jogo pelo TLauncher

## 5. Verificar se Funcionou

No jogo, você pode:
- Usar `/give @s ngmastersmod:fe_ingot` para dar um lingote de ferro (exemplo)
- Procurar minérios no mundo (eles devem gerar baseado na raridade)
- Verificar o log do jogo para mensagens do mod

## Problemas Comuns

### Erro: "Java 17 required"
- Instale Java 17 (veja passo 1)

### Erro: "Plugin not found"
- Verifique se o `settings.gradle` tem o `pluginManagement` configurado

### Mod não aparece no jogo
- Verifique se o Fabric está instalado
- Verifique se o arquivo `.jar` está na pasta `mods`
- Verifique os logs em `.minecraft/logs/latest.log`

